package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderSimpleStar: ImageVector
    get() {
        if (_FolderSimpleStar != null) {
            return _FolderSimpleStar!!
        }
        _FolderSimpleStar = ImageVector.Builder(
            name = "FolderSimpleStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 40f, 44f)
                horizontalLineTo(93.33f)
                arcToRelative(20.12f, 20.12f, 0f, false, true, 12f, 4f)
                lineTo(132f, 68f)
                horizontalLineToRelative(84f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(130.67f)
                arcToRelative(20.12f, 20.12f, 0f, false, true, -12f, -4f)
                lineTo(92f, 68f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 120f, 208f)
                close()
                moveToRelative(119.64f, -37.13f)
                lineToRelative(-20.58f, 17f)
                lineToRelative(6.25f, 25.26f)
                arcToRelative(12f, 12f, 0f, false, true, -17.73f, 13.22f)
                lineTo(184f, 212.46f)
                lineToRelative(-23.58f, 13.88f)
                arcToRelative(12f, 12f, 0f, false, true, -17.73f, -13.22f)
                lineToRelative(6.25f, -25.26f)
                lineToRelative(-20.58f, -17f)
                arcToRelative(12f, 12f, 0f, false, true, 6.72f, -21.22f)
                lineToRelative(27.42f, -2.12f)
                lineTo(173f, 123.24f)
                arcToRelative(12f, 12f, 0f, false, true, 22f, 0f)
                lineToRelative(10.48f, 24.29f)
                lineToRelative(27.42f, 2.12f)
                arcToRelative(12f, 12f, 0f, false, true, 6.72f, 21.22f)
                close()
                moveToRelative(-38.2f, 0.42f)
                lineToRelative(-5f, -0.39f)
                arcToRelative(12f, 12f, 0f, false, true, -10.09f, -7.21f)
                lineToRelative(-2.33f, -5.4f)
                lineToRelative(-2.33f, 5.4f)
                arcToRelative(12f, 12f, 0f, false, true, -10.1f, 7.21f)
                lineToRelative(-5f, 0.39f)
                lineToRelative(3.48f, 2.87f)
                arcToRelative(12f, 12f, 0f, false, true, 4f, 12.13f)
                lineToRelative(-1.21f, 4.89f)
                lineToRelative(5.07f, -3f)
                arcToRelative(12f, 12f, 0f, false, true, 12.18f, 0f)
                lineToRelative(5.07f, 3f)
                lineTo(194f, 186.29f)
                arcToRelative(12f, 12f, 0f, false, true, 4f, -12.13f)
                close()
            }
        }.build()
        return _FolderSimpleStar!!
    }

@Suppress("ObjectPropertyName")
private var _FolderSimpleStar: ImageVector? = null
