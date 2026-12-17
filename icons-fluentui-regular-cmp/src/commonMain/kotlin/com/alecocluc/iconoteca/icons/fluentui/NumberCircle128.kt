package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle128: ImageVector
    get() {
        if (_NumberCircle128 != null) {
            return _NumberCircle128!!
        }
        _NumberCircle128 = ImageVector.Builder(
            name = "NumberCircle128",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(1.5f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.47f, -0.2f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.03f, 0.07f)
                lineToRelative(-0.1f, 0.29f)
                curveToRelative(-0.1f, 0.24f, -0.27f, 0.58f, -0.5f, 0.96f)
                arcToRelative(5.7f, 5.7f, 0f, false, true, -2.46f, 2.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.62f, 1.36f)
                arcTo(7.02f, 7.02f, 0f, false, false, 14f, 11.1f)
                verticalLineToRelative(8.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(-1.47f, -0.2f)
                close()
            }
        }.build()
        return _NumberCircle128!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle128: ImageVector? = null
