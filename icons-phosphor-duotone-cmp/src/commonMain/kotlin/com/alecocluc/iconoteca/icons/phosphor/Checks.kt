package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Checks: ImageVector
    get() {
        if (_Checks != null) {
            return _Checks!!
        }
        _Checks = ImageVector.Builder(
            name = "Checks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 32f, 48f)
                horizontalLineTo(224f)
                arcTo(16f, 16f, 0f, false, true, 240f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(141.66f, 101.66f)
                lineToRelative(-56f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(80f, 140.69f)
                lineToRelative(50.34f, -50.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveToRelative(72f, -11.32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(152f, 140.69f)
                lineToRelative(-10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(16f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 90.34f)
                close()
            }
        }.build()
        return _Checks!!
    }

@Suppress("ObjectPropertyName")
private var _Checks: ImageVector? = null
