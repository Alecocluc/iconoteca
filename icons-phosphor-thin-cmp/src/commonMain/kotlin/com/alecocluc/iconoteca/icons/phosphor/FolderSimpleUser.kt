package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderSimpleUser: ImageVector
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
            ) {
                moveTo(207.5f, 199.3f)
                arcToRelative(28f, 28f, 0f, true, false, -31f, 0f)
                arcTo(36.24f, 36.24f, 0f, false, false, 156.13f, 223f)
                arcToRelative(4f, 4f, 0f, false, false, 2.84f, 4.89f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, 1f, 0.14f)
                arcToRelative(4f, 4f, 0f, false, false, 3.87f, -3f)
                curveToRelative(3.29f, -12.38f, 14.85f, -21f, 28.13f, -21f)
                reflectiveCurveToRelative(24.84f, 8.65f, 28.13f, 21f)
                arcToRelative(4f, 4f, 0f, true, false, 7.73f, -2.05f)
                arcTo(36.22f, 36.22f, 0f, false, false, 207.5f, 199.3f)
                close()
                moveTo(172f, 176f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 172f, 176f)
                close()
                moveToRelative(56f, -88f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(130.67f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, -7.2f, -2.4f)
                lineTo(95.73f, 60.8f)
                arcToRelative(4f, 4f, 0f, false, false, -2.4f, -0.8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(93.33f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, 7.2f, 2.4f)
                lineToRelative(27.74f, 20.8f)
                arcToRelative(4f, 4f, 0f, false, false, 2.4f, 0.8f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 88f)
                close()
            }
        }.build()
        return _FolderSimpleUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleUser: ImageVector? = null
