package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SpinnerGap: ImageVector
    get() {
        if (_SpinnerGap != null) {
            return _SpinnerGap!!
        }
        _SpinnerGap = ImageVector.Builder(
            name = "SpinnerGap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134f, 32f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(90f, 90f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-46.5f, 47f)
                arcTo(6f, 6f, 0f, false, false, 169f, 177.5f)
                lineToRelative(22.63f, 22.62f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(128f, 186f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(192f)
                arcTo(6f, 6f, 0f, false, false, 128f, 186f)
                close()
                moveTo(78.5f, 169f)
                lineTo(55.88f, 191.64f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineTo(87f, 177.5f)
                arcTo(6f, 6f, 0f, true, false, 78.5f, 169f)
                close()
                moveTo(70f, 128f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 70f, 128f)
                close()
                moveTo(64.36f, 55.88f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(78.5f, 87f)
                arcTo(6f, 6f, 0f, true, false, 87f, 78.5f)
                close()
            }
        }.build()
        return _SpinnerGap!!
    }

@Suppress("ObjectPropertyName")
private var _SpinnerGap: ImageVector? = null
