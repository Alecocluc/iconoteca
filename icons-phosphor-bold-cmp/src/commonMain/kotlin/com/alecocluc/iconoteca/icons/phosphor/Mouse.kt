package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Mouse: ImageVector
    get() {
        if (_Mouse != null) {
            return _Mouse!!
        }
        _Mouse = ImageVector.Builder(
            name = "Mouse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 12f)
                horizontalLineTo(112f)
                arcTo(68.07f, 68.07f, 0f, false, false, 44f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, 68f)
                horizontalLineToRelative(32f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, -68f)
                verticalLineTo(80f)
                arcTo(68.07f, 68.07f, 0f, false, false, 144f, 12f)
                close()
                moveToRelative(44f, 68f)
                verticalLineToRelative(20f)
                horizontalLineTo(140f)
                verticalLineTo(36f)
                horizontalLineToRelative(4f)
                arcTo(44.05f, 44.05f, 0f, false, true, 188f, 80f)
                close()
                moveTo(112f, 36f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(64f)
                horizontalLineTo(68f)
                verticalLineTo(80f)
                arcTo(44.05f, 44.05f, 0f, false, true, 112f, 36f)
                close()
                moveToRelative(32f, 184f)
                horizontalLineTo(112f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                verticalLineTo(124f)
                horizontalLineTo(188f)
                verticalLineToRelative(52f)
                arcTo(44.05f, 44.05f, 0f, false, true, 144f, 220f)
                close()
            }
        }.build()
        return _Mouse!!
    }

@Suppress("ObjectPropertyName")
private var _Mouse: ImageVector? = null
