package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle148: ImageVector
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
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(2.5f, -29.75f)
                verticalLineToRelative(18.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(19.67f)
                curveToRelative(-1f, 1.3f, -2.4f, 2.55f, -4.32f, 3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -0.86f, -2.34f)
                arcToRelative(8f, 8f, 0f, false, false, 4.11f, -3.84f)
                arcToRelative(12.47f, 12.47f, 0f, false, false, 1.09f, -2.72f)
                verticalLineTo(14f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.48f, 0.26f)
                close()
            }
        }.build()
        return _NumberCircle148!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle148: ImageVector? = null
