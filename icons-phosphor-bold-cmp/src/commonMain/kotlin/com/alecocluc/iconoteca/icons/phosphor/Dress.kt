package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Dress: ImageVector
    get() {
        if (_Dress != null) {
            return _Dress!!
        }
        _Dress = ImageVector.Builder(
            name = "Dress",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.38f, 208.12f)
                curveToRelative(-0.06f, -0.12f, -0.11f, -0.25f, -0.17f, -0.37f)
                lineToRelative(-44.54f, -94.87f)
                lineTo(193f, 82.56f)
                curveToRelative(0.06f, -0.09f, 0.12f, -0.18f, 0.17f, -0.27f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -20.58f)
                curveToRelative(-0.14f, -0.24f, -0.3f, -0.48f, -0.46f, -0.71f)
                lineTo(172f, 31.44f)
                verticalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(31f)
                lineToRelative(-4.38f, 5.47f)
                arcToRelative(20f, 20f, 0f, false, true, -31.24f, 0f)
                lineTo(108f, 31f)
                verticalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(31.44f)
                lineTo(63.31f, 61f)
                curveToRelative(-0.16f, 0.23f, -0.32f, 0.47f, -0.46f, 0.71f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 20.58f)
                curveToRelative(0f, 0.09f, 0.11f, 0.18f, 0.17f, 0.27f)
                lineToRelative(19.31f, 30.32f)
                lineTo(37.79f, 207.75f)
                curveToRelative(-0.06f, 0.12f, -0.11f, 0.25f, -0.17f, 0.37f)
                arcTo(20f, 20f, 0f, false, false, 56f, 236f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 18.39f, -27.88f)
                close()
                moveTo(128f, 68f)
                arcToRelative(43.75f, 43.75f, 0f, false, false, 31.21f, -13f)
                lineToRelative(12f, 17.1f)
                lineTo(153.42f, 100f)
                horizontalLineTo(102.58f)
                lineTo(84.82f, 72.12f)
                lineToRelative(12f, -17.1f)
                arcTo(43.75f, 43.75f, 0f, false, false, 128f, 68f)
                close()
                moveTo(62.31f, 212f)
                lineToRelative(41.31f, -88f)
                horizontalLineToRelative(48.76f)
                lineToRelative(41.31f, 88f)
                close()
            }
        }.build()
        return _Dress!!
    }

@Suppress("ObjectPropertyName")
private var _Dress: ImageVector? = null
