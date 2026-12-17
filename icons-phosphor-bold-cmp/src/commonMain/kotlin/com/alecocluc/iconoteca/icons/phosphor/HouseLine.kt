package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HouseLine: ImageVector
    get() {
        if (_HouseLine != null) {
            return _HouseLine!!
        }
        _HouseLine = ImageVector.Builder(
            name = "HouseLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 204f)
                horizontalLineTo(228f)
                verticalLineTo(115.55f)
                arcToRelative(20.07f, 20.07f, 0f, false, false, -6.44f, -14.7f)
                lineTo(141.61f, 25.38f)
                lineToRelative(-0.16f, -0.15f)
                arcToRelative(19.93f, 19.93f, 0f, false, false, -26.91f, 0f)
                lineToRelative(-0.17f, 0.15f)
                lineTo(34.44f, 100.85f)
                arcTo(20.07f, 20.07f, 0f, false, false, 28f, 115.55f)
                verticalLineTo(204f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(52f, 117.28f)
                lineToRelative(76f, -71.75f)
                lineToRelative(76f, 71.75f)
                verticalLineTo(204f)
                horizontalLineTo(164f)
                verticalLineTo(160f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(112f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(44f)
                horizontalLineTo(52f)
                close()
                moveTo(140f, 204f)
                horizontalLineTo(116f)
                verticalLineTo(164f)
                horizontalLineToRelative(24f)
                close()
            }
        }.build()
        return _HouseLine!!
    }

@Suppress("ObjectPropertyName")
private var _HouseLine: ImageVector? = null
