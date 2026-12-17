package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle124: ImageVector
    get() {
        if (_NumberCircle124 != null) {
            return _NumberCircle124!!
        }
        _NumberCircle124 = ImageVector.Builder(
            name = "NumberCircle124",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, -0.15f)
                curveToRelative(-0.1f, 0.48f, -0.4f, 1.12f, -0.87f, 1.7f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -1.63f, 1.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.48f, 1.42f)
                arcTo(4.99f, 4.99f, 0f, false, false, 12f, 10.1f)
                verticalLineToRelative(6.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-9f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
            }
        }.build()
        return _NumberCircle124!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle124: ImageVector? = null
