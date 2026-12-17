package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bridge: ImageVector
    get() {
        if (_Bridge != null) {
            return _Bridge!!
        }
        _Bridge = ImageVector.Builder(
            name = "Bridge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 164f)
                horizontalLineTo(196f)
                verticalLineTo(88.09f)
                arcToRelative(67.81f, 67.81f, 0f, false, false, 34.5f, 31f)
                arcToRelative(4f, 4f, 0f, true, false, 3f, -7.42f)
                arcTo(59.77f, 59.77f, 0f, false, true, 196f, 56f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcTo(60f, 60f, 0f, false, true, 68f, 56f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(59.77f, 59.77f, 0f, false, true, -37.5f, 55.64f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, 7.42f)
                arcToRelative(67.81f, 67.81f, 0f, false, false, 34.5f, -31f)
                verticalLineTo(164f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(60f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(172f)
                horizontalLineTo(188f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(172f)
                horizontalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-84f, -43f)
                verticalLineToRelative(43f)
                horizontalLineTo(108f)
                verticalLineTo(121f)
                arcToRelative(68f, 68f, 0f, false, false, 40f, 0f)
                close()
                moveTo(68f, 88f)
                arcToRelative(68.43f, 68.43f, 0f, false, false, 32f, 30f)
                verticalLineToRelative(46f)
                horizontalLineTo(68f)
                close()
                moveToRelative(88f, 76f)
                verticalLineTo(118f)
                arcToRelative(68.43f, 68.43f, 0f, false, false, 32f, -30f)
                verticalLineToRelative(76f)
                close()
            }
        }.build()
        return _Bridge!!
    }

@Suppress("ObjectPropertyName")
private var _Bridge: ImageVector? = null
