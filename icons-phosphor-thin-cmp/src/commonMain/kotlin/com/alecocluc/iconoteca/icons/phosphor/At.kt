package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.At: ImageVector
    get() {
        if (_At != null) {
            return _At!!
        }
        _At = ImageVector.Builder(
            name = "At",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcToRelative(100f, 100f, 0f, false, false, 0f, 200f)
                curveToRelative(20.76f, 0f, 42.52f, -6.23f, 58.21f, -16.66f)
                arcToRelative(4f, 4f, 0f, true, false, -4.43f, -6.67f)
                curveTo(167.35f, 214.27f, 147.24f, 220f, 128f, 220f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                curveToRelative(0f, 31.32f, -15f, 36f, -24f, 36f)
                reflectiveCurveToRelative(-24f, -4.68f, -24f, -36f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(14.75f)
                arcToRelative(44f, 44f, 0f, true, false, 2.82f, 45.94f)
                curveTo(171.46f, 163.58f, 181.66f, 172f, 196f, 172f)
                curveToRelative(20f, 0f, 32f, -16.45f, 32f, -44f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 136f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 164f)
                close()
            }
        }.build()
        return _At!!
    }

@Suppress("ObjectPropertyName")
private var _At: ImageVector? = null
