package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderNotchPlus: ImageVector
    get() {
        if (_FolderNotchPlus != null) {
            return _FolderNotchPlus!!
        }
        _FolderNotchPlus = ImageVector.Builder(
            name = "FolderNotchPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 76f)
                horizontalLineTo(129.33f)
                lineToRelative(-28.8f, -21.6f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -7.2f, -2.4f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 64f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216f, 76f)
                close()
                moveTo(36f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(93.33f)
                arcToRelative(4f, 4f, 0f, false, true, 2.4f, 0.8f)
                lineTo(121.33f, 80f)
                lineTo(95.73f, 99.2f)
                arcToRelative(4f, 4f, 0f, false, true, -2.4f, 0.8f)
                horizontalLineTo(36f)
                close()
                moveTo(220f, 200f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(108f)
                horizontalLineTo(93.33f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, 7.2f, -2.4f)
                lineTo(129.33f, 84f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-64f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(156f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 156f, 152f)
                close()
            }
        }.build()
        return _FolderNotchPlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderNotchPlus: ImageVector? = null
