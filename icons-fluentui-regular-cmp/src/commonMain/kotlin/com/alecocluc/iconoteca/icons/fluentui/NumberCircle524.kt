package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle524: ImageVector
    get() {
        if (_NumberCircle524 != null) {
            return _NumberCircle524!!
        }
        _NumberCircle524 = ImageVector.Builder(
            name = "NumberCircle524",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 7f)
                curveToRelative(-0.4f, 0f, -0.72f, 0.3f, -0.75f, 0.7f)
                lineToRelative(-0.25f, 3.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.8f, 0.8f)
                horizontalLineToRelative(0.05f)
                arcToRelative(26.09f, 26.09f, 0f, false, true, 0.75f, -0.03f)
                curveToRelative(0.46f, 0f, 0.93f, 0f, 1.18f, 0.03f)
                arcToRelative(2f, 2f, 0f, true, true, -2.1f, 2.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.36f, 0.62f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 3.67f, -4.93f)
                arcToRelative(10.4f, 10.4f, 0f, false, false, -1.43f, -0.04f)
                lineToRelative(0.14f, -1.99f)
                horizontalLineToRelative(2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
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
        return _NumberCircle524!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle524: ImageVector? = null
