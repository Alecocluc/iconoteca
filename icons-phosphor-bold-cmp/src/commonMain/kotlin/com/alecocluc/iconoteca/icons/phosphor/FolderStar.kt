package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FolderStar: ImageVector
    get() {
        if (_FolderStar != null) {
            return _FolderStar!!
        }
        _FolderStar = ImageVector.Builder(
            name = "FolderStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112.56f, 196f)
                horizontalLineTo(44f)
                verticalLineTo(92f)
                horizontalLineTo(212f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(133.39f)
                lineToRelative(-26f, -29.29f)
                horizontalLineToRelative(0f)
                arcTo(20f, 20f, 0f, false, false, 92.41f, 32f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 52f)
                verticalLineTo(200.62f)
                arcTo(19.41f, 19.41f, 0f, false, false, 39.38f, 220f)
                horizontalLineToRelative(73.18f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(44f, 56f)
                horizontalLineTo(90.61f)
                lineToRelative(10.67f, 12f)
                horizontalLineTo(44f)
                close()
                moveTo(243.44f, 158f)
                arcToRelative(12f, 12f, 0f, false, false, -10.52f, -8.34f)
                lineToRelative(-27.42f, -2.12f)
                lineTo(195f, 123.25f)
                arcToRelative(12f, 12f, 0f, false, false, -22f, 0f)
                lineTo(162.5f, 147.53f)
                lineToRelative(-27.42f, 2.12f)
                arcToRelative(12f, 12f, 0f, false, false, -6.72f, 21.22f)
                lineToRelative(20.58f, 17f)
                lineToRelative(-6.25f, 25.26f)
                arcToRelative(12f, 12f, 0f, false, false, 17.73f, 13.22f)
                lineTo(184f, 212.46f)
                lineToRelative(23.58f, 13.88f)
                arcToRelative(12f, 12f, 0f, false, false, 17.73f, -13.22f)
                lineToRelative(-6.25f, -25.26f)
                lineToRelative(20.58f, -17f)
                arcTo(12f, 12f, 0f, false, false, 243.44f, 158f)
                close()
                moveTo(198f, 174.16f)
                arcToRelative(12f, 12f, 0f, false, false, -4f, 12.13f)
                lineToRelative(1.21f, 4.89f)
                lineToRelative(-5.07f, -3f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, -12.18f, 0f)
                lineToRelative(-5.07f, 3f)
                lineToRelative(1.21f, -4.89f)
                arcToRelative(12f, 12f, 0f, false, false, -4f, -12.13f)
                lineToRelative(-3.48f, -2.87f)
                lineToRelative(5f, -0.39f)
                arcToRelative(12f, 12f, 0f, false, false, 10.1f, -7.21f)
                lineToRelative(2.33f, -5.4f)
                lineToRelative(2.33f, 5.4f)
                arcToRelative(12f, 12f, 0f, false, false, 10.09f, 7.21f)
                lineToRelative(5f, 0.39f)
                close()
            }
        }.build()
        return _FolderStar!!
    }

@Suppress("ObjectPropertyName")
private var _FolderStar: ImageVector? = null
