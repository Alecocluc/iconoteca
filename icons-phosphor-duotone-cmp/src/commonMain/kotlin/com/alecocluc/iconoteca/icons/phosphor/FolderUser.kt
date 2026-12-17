package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FolderUser: ImageVector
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
                moveToRelative(24f, -88f)
                horizontalLineTo(131.31f)
                lineTo(104f, 44.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 92.69f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200.61f)
                arcTo(15.4f, 15.4f, 0f, false, false, 39.38f, 216f)
                horizontalLineToRelative(81.18f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(216f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 216f, 72f)
                close()
                moveTo(92.69f, 56f)
                lineToRelative(16f, 16f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                close()
            }
        }.build()
        return _FolderUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderUser: ImageVector? = null
