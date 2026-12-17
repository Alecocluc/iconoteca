package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Chair: ImageVector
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
                moveTo(208f, 128f)
                horizontalLineTo(180f)
                verticalLineTo(108f)
                horizontalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 40f)
                verticalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(76f)
                verticalLineToRelative(20f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(8f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(148f)
                arcTo(20f, 20f, 0f, false, false, 208f, 128f)
                close()
                moveTo(68f, 44f)
                horizontalLineTo(188f)
                verticalLineTo(84f)
                horizontalLineTo(68f)
                close()
                moveToRelative(32f, 64f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(20f)
                horizontalLineTo(100f)
                close()
                moveToRelative(104f, 60f)
                horizontalLineTo(52f)
                verticalLineTo(152f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _Chair!!
    }

@Suppress("ObjectPropertyName")
private var _Chair: ImageVector? = null
