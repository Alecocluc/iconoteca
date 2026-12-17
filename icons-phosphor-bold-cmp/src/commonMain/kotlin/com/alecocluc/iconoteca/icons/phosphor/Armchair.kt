package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Armchair: ImageVector
    get() {
        if (_Armchair != null) {
            return _Armchair!!
        }
        _Armchair = ImageVector.Builder(
            name = "Armchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 78.53f)
                verticalLineTo(72f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, -44f, -44f)
                horizontalLineTo(80f)
                arcTo(44.05f, 44.05f, 0f, false, false, 36f, 72f)
                verticalLineToRelative(6.53f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 99f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(177.51f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -99f)
                close()
                moveTo(80f, 52f)
                horizontalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(4.62f)
                arcTo(52.09f, 52.09f, 0f, false, false, 152.17f, 124f)
                horizontalLineTo(103.83f)
                arcTo(52.09f, 52.09f, 0f, false, false, 60f, 76.62f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, true, 80f, 52f)
                close()
                moveTo(206.81f, 155.86f)
                arcTo(12f, 12f, 0f, false, false, 196f, 167.8f)
                verticalLineTo(196f)
                horizontalLineTo(60f)
                verticalLineTo(167.8f)
                arcToRelative(12f, 12f, 0f, false, false, -10.81f, -11.94f)
                arcTo(28f, 28f, 0f, true, true, 80f, 128f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(148f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(128f)
                arcToRelative(28f, 28f, 0f, true, true, 30.81f, 27.86f)
                close()
            }
        }.build()
        return _Armchair!!
    }

@Suppress("ObjectPropertyName")
private var _Armchair: ImageVector? = null
