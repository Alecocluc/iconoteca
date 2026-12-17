package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle724: ImageVector
    get() {
        if (_NumberCircle724 != null) {
            return _NumberCircle724!!
        }
        _NumberCircle724 = ImageVector.Builder(
            name = "NumberCircle724",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(-0.88f, 15.49f)
                lineToRelative(0.13f, 0.01f)
                verticalLineToRelative(0.01f)
                curveToRelative(0.36f, 0f, 0.68f, -0.25f, 0.74f, -0.62f)
                curveToRelative(0.86f, -5.12f, 3.8f, -8.61f, 3.83f, -8.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.57f, -1.24f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.75f, 0.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.01f)
                arcToRelative(21.24f, 21.24f, 0f, false, false, -3.26f, 8.12f)
                curveToRelative(-0.06f, 0.4f, 0.21f, 0.79f, 0.62f, 0.86f)
                close()
            }
        }.build()
        return _NumberCircle724!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle724: ImageVector? = null
