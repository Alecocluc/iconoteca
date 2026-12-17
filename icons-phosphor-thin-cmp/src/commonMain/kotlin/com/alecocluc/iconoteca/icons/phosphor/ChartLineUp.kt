package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChartLineUp: ImageVector
    get() {
        if (_ChartLineUp != null) {
            return _ChartLineUp!!
        }
        _ChartLineUp = ImageVector.Builder(
            name = "ChartLineUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(166.34f)
                lineToRelative(57.17f, -57.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(128f, 138.34f)
                lineTo(190.34f, 76f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(81.66f)
                lineToRelative(-65.17f, 65.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(96f, 117.66f)
                lineToRelative(-60f, 60f)
                verticalLineTo(204f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 208f)
                close()
            }
        }.build()
        return _ChartLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLineUp: ImageVector? = null
