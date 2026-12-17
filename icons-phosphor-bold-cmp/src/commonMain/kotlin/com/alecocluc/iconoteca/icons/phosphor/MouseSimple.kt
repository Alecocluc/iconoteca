package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MouseSimple: ImageVector
    get() {
        if (_MouseSimple != null) {
            return _MouseSimple!!
        }
        _MouseSimple = ImageVector.Builder(
            name = "MouseSimple",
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
                moveToRelative(44f, 164f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, 44f)
                horizontalLineTo(112f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                verticalLineTo(80f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, -44f)
                horizontalLineToRelative(32f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, 44f)
                close()
                moveTo(140f, 64f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _MouseSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MouseSimple: ImageVector? = null
