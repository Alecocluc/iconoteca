package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Stream: ImageVector
    get() {
        if (_Stream != null) {
            return _Stream!!
        }
        _Stream = ImageVector.Builder(
            name = "Stream",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 20f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.89f, 14.65f)
                lineToRelative(-2.94f, 2.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(2.94f, -2.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                close()
                moveTo(6.41f, 4.94f)
                arcTo(0.996f, 0.996f, 0f, true, false, 5f, 6.35f)
                lineToRelative(2.93f, 2.94f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0f)
                curveToRelative(0.38f, -0.39f, 0.38f, -1.02f, -0.01f, -1.41f)
                lineTo(6.41f, 4.94f)
                close()
                moveToRelative(9.71f, 9.71f)
                curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.42f, 0f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(17.64f, 19f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-2.93f, -2.94f)
                close()
                moveToRelative(-0.06f, -5.32f)
                lineToRelative(2.99f, -2.98f)
                curveToRelative(0.39f, -0.4f, 0.39f, -1.03f, 0f, -1.42f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-2.99f, 2.98f)
                curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0f, 1.42f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _Stream!!
    }

@Suppress("ObjectPropertyName")
private var _Stream: ImageVector? = null
