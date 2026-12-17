package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FolderUser: ImageVector
    get() {
        if (_FolderUser != null) {
            return _FolderUser!!
        }
        _FolderUser = ImageVector.Builder(
            name = "FolderUser",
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
                moveTo(216f, 76f)
                horizontalLineTo(129.66f)
                lineTo(101.17f, 47.51f)
                arcTo(12f, 12f, 0f, false, false, 92.69f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200.61f)
                arcTo(11.4f, 11.4f, 0f, false, false, 39.38f, 212f)
                horizontalLineToRelative(81.18f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(39.38f)
                arcTo(3.39f, 3.39f, 0f, false, true, 36f, 200.61f)
                verticalLineTo(84f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216f, 76f)
                close()
                moveTo(40f, 52f)
                horizontalLineTo(92.69f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, 1.17f)
                lineTo(118.34f, 76f)
                horizontalLineTo(36f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 40f, 52f)
                close()
            }
        }.build()
        return _FolderUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderUser: ImageVector? = null
