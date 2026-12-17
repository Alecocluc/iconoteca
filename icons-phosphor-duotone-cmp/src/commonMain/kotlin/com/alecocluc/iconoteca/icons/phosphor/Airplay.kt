package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Airplay: ImageVector
    get() {
        if (_Airplay != null) {
            return _Airplay!!
        }
        _Airplay = ImageVector.Builder(
            name = "Airplay",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 64f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(155.43f)
                lineTo(128f, 160f)
                lineToRelative(-27.43f, 32f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 48f, 48f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134.08f, 154.79f)
                arcToRelative(8f, 8f, 0f, false, false, -12.15f, 0f)
                lineToRelative(-48f, 56f)
                arcTo(8f, 8f, 0f, false, false, 80f, 224f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 6.07f, -13.21f)
                close()
                moveTo(97.39f, 208f)
                lineTo(128f, 172.29f)
                lineTo(158.61f, 208f)
                close()
                moveTo(232f, 64f)
                verticalLineTo(176f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, true, 48f, 40f)
                horizontalLineTo(208f)
                arcTo(24f, 24f, 0f, false, true, 232f, 64f)
                close()
            }
        }.build()
        return _Airplay!!
    }

@Suppress("ObjectPropertyName")
private var _Airplay: ImageVector? = null
