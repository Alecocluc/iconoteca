package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderPlus: ImageVector
    get() {
        if (_FolderPlus != null) {
            return _FolderPlus!!
        }
        _FolderPlus = ImageVector.Builder(
            name = "FolderPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 68f)
                horizontalLineTo(133.39f)
                lineToRelative(-26f, -29.29f)
                arcToRelative(20f, 20f, 0f, false, false, -15f, -6.71f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 52f)
                verticalLineTo(200.62f)
                arcTo(19.41f, 19.41f, 0f, false, false, 39.38f, 220f)
                horizontalLineTo(216.89f)
                arcTo(19.13f, 19.13f, 0f, false, false, 236f, 200.89f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 216f, 68f)
                close()
                moveTo(90.61f, 56f)
                lineToRelative(10.67f, 12f)
                horizontalLineTo(44f)
                verticalLineTo(56f)
                close()
                moveTo(212f, 196f)
                horizontalLineTo(44f)
                verticalLineTo(92f)
                horizontalLineTo(212f)
                close()
                moveToRelative(-72f, -76f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(140f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(156f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _FolderPlus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPlus: ImageVector? = null
