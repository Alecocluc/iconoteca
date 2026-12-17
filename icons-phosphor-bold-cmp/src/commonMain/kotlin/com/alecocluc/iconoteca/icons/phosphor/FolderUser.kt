package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderUser: ImageVector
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
                moveTo(220.51f, 197.94f)
                arcToRelative(36f, 36f, 0f, true, false, -57f, 0f)
                arcToRelative(43.75f, 43.75f, 0f, false, false, -15.08f, 23f)
                arcToRelative(12f, 12f, 0f, false, false, 8.52f, 14.67f)
                arcTo(11.77f, 11.77f, 0f, false, false, 160f, 236f)
                arcToRelative(12f, 12f, 0f, false, false, 11.59f, -8.92f)
                curveTo(174f, 218.2f, 182.35f, 212f, 192f, 212f)
                reflectiveCurveToRelative(18f, 6.2f, 20.4f, 15.08f)
                arcToRelative(12f, 12f, 0f, false, false, 23.19f, -6.17f)
                arcTo(43.7f, 43.7f, 0f, false, false, 220.51f, 197.94f)
                close()
                moveTo(192f, 164f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 192f, 164f)
                close()
                moveToRelative(24f, -96f)
                horizontalLineTo(133.39f)
                lineToRelative(-26f, -29.29f)
                arcTo(20f, 20f, 0f, false, false, 92.41f, 32f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 52f)
                verticalLineTo(200.61f)
                arcTo(19.41f, 19.41f, 0f, false, false, 39.38f, 220f)
                horizontalLineToRelative(73.18f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(44f)
                verticalLineTo(92f)
                horizontalLineTo(212f)
                verticalLineToRelative(16f)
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
        return _FolderUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderUser: ImageVector? = null
