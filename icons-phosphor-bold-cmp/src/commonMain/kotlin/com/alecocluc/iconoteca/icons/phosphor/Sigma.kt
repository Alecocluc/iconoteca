package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Sigma: ImageVector
    get() {
        if (_Sigma != null) {
            return _Sigma!!
        }
        _Sigma = ImageVector.Builder(
            name = "Sigma",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 72f)
                verticalLineTo(60f)
                horizontalLineTo(89f)
                lineToRelative(48.4f, 60.5f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 15f)
                lineTo(89f, 196f)
                horizontalLineToRelative(91f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -9.37f, -19.5f)
                lineToRelative(58f, -72.5f)
                lineToRelative(-58f, -72.5f)
                arcTo(12f, 12f, 0f, false, true, 64f, 36f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _Sigma!!
    }

@Suppress("ObjectPropertyName")
private var _Sigma: ImageVector? = null
