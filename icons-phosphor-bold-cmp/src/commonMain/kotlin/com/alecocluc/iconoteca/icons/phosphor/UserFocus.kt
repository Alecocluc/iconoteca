package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserFocus: ImageVector
    get() {
        if (_UserFocus != null) {
            return _UserFocus!!
        }
        _UserFocus = ImageVector.Builder(
            name = "UserFocus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 48f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(28f)
                arcTo(20f, 20f, 0f, false, true, 228f, 48f)
                close()
                moveTo(216f, 168f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(24f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(28f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(180f)
                arcTo(12f, 12f, 0f, false, false, 216f, 168f)
                close()
                moveTo(76f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(40f, 88f)
                arcTo(12f, 12f, 0f, false, false, 52f, 76f)
                verticalLineTo(52f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(76f)
                arcTo(12f, 12f, 0f, false, false, 40f, 88f)
                close()
                moveToRelative(136f, 92f)
                arcToRelative(12f, 12f, 0f, false, true, -9.6f, -4.79f)
                arcToRelative(48f, 48f, 0f, false, false, -76.82f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -19.18f, -14.42f)
                arcToRelative(72.1f, 72.1f, 0f, false, true, 23.92f, -20.5f)
                arcToRelative(44f, 44f, 0f, true, true, 67.34f, 0f)
                arcToRelative(72.1f, 72.1f, 0f, false, true, 23.92f, 20.5f)
                arcTo(12f, 12f, 0f, false, true, 176f, 180f)
                close()
                moveToRelative(-48f, -48f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, -20f)
                arcTo(20f, 20f, 0f, false, false, 128f, 132f)
                close()
            }
        }.build()
        return _UserFocus!!
    }

@Suppress("ObjectPropertyName")
private var _UserFocus: ImageVector? = null
