package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderSimpleUser: ImageVector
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
                moveToRelative(44f, -76f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(130.67f)
                arcToRelative(20.1f, 20.1f, 0f, false, true, -12f, -4f)
                lineTo(92f, 68f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 40f, 44f)
                horizontalLineTo(93.33f)
                arcToRelative(20.12f, 20.12f, 0f, false, true, 12f, 4f)
                lineTo(132f, 68f)
                horizontalLineToRelative(84f)
                arcTo(20f, 20f, 0f, false, true, 236f, 88f)
                close()
            }
        }.build()
        return _FolderSimpleUser!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleUser: ImageVector? = null
