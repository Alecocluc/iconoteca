package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Stream: ImageVector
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
                moveToRelative(13.943f, 8.619f)
                lineToRelative(4.404f, -4.392f)
                lineToRelative(1.413f, 1.416f)
                lineToRelative(-4.405f, 4.392f)
                close()
                moveTo(8.32f, 9.68f)
                lineToRelative(0.31f, 0.32f)
                lineToRelative(1.42f, -1.41f)
                lineToRelative(-4.02f, -4.04f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.31f, -0.32f)
                lineToRelative(-1.42f, 1.41f)
                lineToRelative(4.02f, 4.05f)
                close()
                moveToRelative(7.09f, 4.26f)
                lineTo(14f, 15.35f)
                lineToRelative(3.99f, 4.01f)
                lineToRelative(0.35f, 0.35f)
                lineToRelative(1.42f, -1.41f)
                lineToRelative(-3.99f, -4.01f)
                close()
                moveToRelative(-6.82f, 0.01f)
                lineToRelative(-4.03f, 4.01f)
                lineToRelative(-0.32f, 0.33f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(4.03f, -4.02f)
                lineToRelative(0.33f, -0.32f)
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
