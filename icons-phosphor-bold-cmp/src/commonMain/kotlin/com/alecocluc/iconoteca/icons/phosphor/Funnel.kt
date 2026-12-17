package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Funnel: ImageVector
    get() {
        if (_Funnel != null) {
            return _Funnel!!
        }
        _Funnel = ImageVector.Builder(
            name = "Funnel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.29f, 47.91f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 25.2f, 69.45f)
                lineToRelative(0.12f, 0.14f)
                lineTo(92f, 140.75f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 31.1f, 16.64f)
                lineToRelative(32f, -21.33f)
                arcTo(20f, 20f, 0f, false, false, 164f, 194.66f)
                verticalLineTo(140.75f)
                lineToRelative(66.67f, -71.16f)
                lineToRelative(0.12f, -0.14f)
                arcTo(20f, 20f, 0f, false, false, 234.29f, 47.91f)
                close()
                moveToRelative(-88.88f, 77.58f)
                arcTo(19.93f, 19.93f, 0f, false, false, 140f, 139.17f)
                verticalLineToRelative(53.35f)
                lineToRelative(-24f, 16f)
                verticalLineTo(139.17f)
                arcToRelative(19.93f, 19.93f, 0f, false, false, -5.41f, -13.68f)
                lineTo(49.23f, 60f)
                horizontalLineTo(206.77f)
                close()
            }
        }.build()
        return _Funnel!!
    }

@Suppress("ObjectPropertyName")
private var _Funnel: ImageVector? = null
