package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle148: ImageVector
    get() {
        if (_NumberCircle148 != null) {
            return _NumberCircle148!!
        }
        _NumberCircle148 = ImageVector.Builder(
            name = "NumberCircle148",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(2.5f, 10.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.47f, -0.27f)
                lineToRelative(-0.01f, 0.04f)
                arcToRelative(6.38f, 6.38f, 0f, false, true, -0.22f, 0.76f)
                curveToRelative(-0.18f, 0.51f, -0.46f, 1.21f, -0.87f, 1.96f)
                arcToRelative(8f, 8f, 0f, false, true, -4.11f, 3.84f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0.86f, 2.34f)
                arcTo(9.73f, 9.73f, 0f, false, false, 24f, 19.67f)
                verticalLineToRelative(13.08f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-18.5f)
                close()
            }
        }.build()
        return _NumberCircle148!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle148: ImageVector? = null
