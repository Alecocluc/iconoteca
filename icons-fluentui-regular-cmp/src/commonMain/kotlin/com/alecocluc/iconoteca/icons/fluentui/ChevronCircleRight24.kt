package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleRight24: ImageVector
    get() {
        if (_ChevronCircleRight24 != null) {
            return _ChevronCircleRight24!!
        }
        _ChevronCircleRight24 = ImageVector.Builder(
            name = "ChevronCircleRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
                moveToRelative(1.5f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -17f, 0f)
                close()
                moveToRelative(6.47f, 4.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineTo(13.44f, 12f)
                lineTo(9.97f, 8.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(4f, 4f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                close()
            }
        }.build()
        return _ChevronCircleRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleRight24: ImageVector? = null
