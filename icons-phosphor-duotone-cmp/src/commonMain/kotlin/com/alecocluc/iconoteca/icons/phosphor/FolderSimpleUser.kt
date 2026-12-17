package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderSimpleUser: ImageVector
    get() {
        if (_FolderSimpleUser != null) {
            return _FolderSimpleUser!!
        }
        _FolderSimpleUser = ImageVector.Builder(
            name = "FolderSimpleUser",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 176f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 216f, 176f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.61f, 198.62f)
                arcToRelative(32f, 32f, 0f, true, false, -45.23f, 0f)
                arcToRelative(40f, 40f, 0f, false, false, -17.11f, 23.32f)
                arcToRelative(8f, 8f, 0f, false, false, 5.67f, 9.79f)
                arcTo(8.15f, 8.15f, 0f, false, false, 160f, 232f)
                arcToRelative(8f, 8f, 0f, false, false, 7.73f, -5.95f)
                curveTo(170.56f, 215.42f, 180.54f, 208f, 192f, 208f)
                reflectiveCurveToRelative(21.44f, 7.42f, 24.27f, 18.05f)
                arcToRelative(8f, 8f, 0f, true, false, 15.46f, -4.11f)
                arcTo(40f, 40f, 0f, false, false, 214.61f, 198.62f)
                close()
                moveTo(192f, 160f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 192f, 160f)
                close()
                moveToRelative(40f, -72f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                horizontalLineTo(130.67f)
                arcToRelative(16.12f, 16.12f, 0f, false, true, -9.6f, -3.2f)
                lineTo(93.33f, 64f)
                horizontalLineTo(40f)
                verticalLineTo(200f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 40f, 48f)
                horizontalLineTo(93.33f)
                arcToRelative(16.12f, 16.12f, 0f, false, true, 9.6f, 3.2f)
                lineTo(130.67f, 72f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 88f)
                close()
            }
        }.build()
        return _FolderSimpleUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleUser: ImageVector? = null
