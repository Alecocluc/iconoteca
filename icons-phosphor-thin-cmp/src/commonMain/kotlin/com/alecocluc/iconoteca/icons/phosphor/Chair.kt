package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Chair: ImageVector
    get() {
        if (_Chair != null) {
            return _Chair!!
        }
        _Chair = ImageVector.Builder(
            name = "Chair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 140f)
                horizontalLineTo(172f)
                verticalLineTo(100f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 40f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(84f)
                verticalLineToRelative(40f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(60f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(180f)
                horizontalLineTo(188f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(180f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 208f, 140f)
                close()
                moveTo(60f, 88f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(64f)
                arcTo(4f, 4f, 0f, false, true, 60f, 88f)
                close()
                moveToRelative(32f, 12f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(40f)
                horizontalLineTo(92f)
                close()
                moveToRelative(120f, 68f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Chair!!
    }

@Suppress("ObjectPropertyName")
private var _Chair: ImageVector? = null
