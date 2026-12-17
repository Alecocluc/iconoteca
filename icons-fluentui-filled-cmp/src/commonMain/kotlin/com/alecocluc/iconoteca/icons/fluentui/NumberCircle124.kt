package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle124: ImageVector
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
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveToRelative(1.5f, -14.75f)
                verticalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(10.1f)
                arcToRelative(4.99f, 4.99f, 0f, false, true, -2.01f, 1.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.48f, -1.42f)
                curveToRelative(0.57f, -0.2f, 1.15f, -0.64f, 1.63f, -1.23f)
                curveToRelative(0.47f, -0.59f, 0.78f, -1.23f, 0.87f, -1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.49f, 0.14f)
                close()
            }
        }.build()
        return _NumberCircle124!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle124: ImageVector? = null
