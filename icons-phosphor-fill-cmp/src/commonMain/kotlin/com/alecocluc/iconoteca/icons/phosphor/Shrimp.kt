package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Shrimp: ImageVector
    get() {
        if (_Shrimp != null) {
            return _Shrimp!!
        }
        _Shrimp = ImageVector.Builder(
            name = "Shrimp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 116f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 136f, 116f)
                close()
                moveTo(240f, 60f)
                arcToRelative(28f, 28f, 0f, false, true, -16.2f, 25.38f)
                arcTo(80.09f, 80.09f, 0f, false, true, 144f, 160f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(120f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(80f, 80f, 0f, false, true, 96f, 72f)
                horizontalLineTo(212f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(128f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(84f)
                arcTo(28f, 28f, 0f, false, true, 240f, 60f)
                close()
                moveTo(85.72f, 182.2f)
                arcToRelative(8f, 8f, 0f, false, false, -11.16f, -1.86f)
                lineToRelative(-15.36f, 11f)
                arcToRelative(8f, 8f, 0f, false, false, 9.3f, 13f)
                lineToRelative(15.36f, -11f)
                arcTo(8f, 8f, 0f, false, false, 85.72f, 182.2f)
                close()
                moveToRelative(-1.5f, -35.62f)
                lineTo(45.55f, 129f)
                arcToRelative(8f, 8f, 0f, true, false, -6.62f, 14.56f)
                lineTo(77.6f, 161.15f)
                arcToRelative(8f, 8f, 0f, false, false, 10.59f, -4f)
                arcTo(8f, 8f, 0f, false, false, 84.22f, 146.58f)
                close()
                moveTo(207.5f, 88f)
                horizontalLineTo(120f)
                verticalLineToRelative(56f)
                horizontalLineToRelative(24f)
                arcTo(64.09f, 64.09f, 0f, false, false, 207.5f, 88f)
                close()
            }
        }.build()
        return _Shrimp!!
    }

@Suppress("ObjectPropertyName")
private var _Shrimp: ImageVector? = null
