package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderLock: ImageVector
    get() {
        if (_FolderLock != null) {
            return _FolderLock!!
        }
        _FolderLock = ImageVector.Builder(
            name = "FolderLock",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 152f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(164f)
                arcTo(12f, 12f, 0f, false, false, 224f, 152f)
                close()
                moveToRelative(-44f, -4f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(180f)
                close()
                moveToRelative(32f, 48f)
                horizontalLineTo(164f)
                verticalLineTo(176f)
                horizontalLineToRelative(48f)
                close()
                moveToRelative(4f, -128f)
                horizontalLineTo(133.39f)
                lineToRelative(-26f, -29.29f)
                arcToRelative(20f, 20f, 0f, false, false, -15f, -6.71f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 52f)
                verticalLineTo(200.62f)
                arcTo(19.41f, 19.41f, 0f, false, false, 39.38f, 220f)
                horizontalLineToRelative(65.18f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(44f)
                verticalLineTo(92f)
                horizontalLineTo(212f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 216f, 68f)
                close()
                moveTo(44f, 68f)
                verticalLineTo(56f)
                horizontalLineTo(90.61f)
                lineToRelative(10.67f, 12f)
                close()
            }
        }.build()
        return _FolderLock!!
    }

@Suppress("ObjectPropertyName")
private var _FolderLock: ImageVector? = null
