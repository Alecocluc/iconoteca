package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.InstagramLogo: ImageVector
    get() {
        if (_InstagramLogo != null) {
            return _InstagramLogo!!
        }
        _InstagramLogo = ImageVector.Builder(
            name = "InstagramLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 84f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 84f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 164f)
                close()
                moveTo(176f, 28f)
                horizontalLineTo(80f)
                arcTo(52.06f, 52.06f, 0f, false, false, 28f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, 52f)
                horizontalLineToRelative(96f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, -52f)
                verticalLineTo(80f)
                arcTo(52.06f, 52.06f, 0f, false, false, 176f, 28f)
                close()
                moveToRelative(44f, 148f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, 44f)
                horizontalLineTo(80f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                verticalLineTo(80f)
                arcTo(44.05f, 44.05f, 0f, false, true, 80f, 36f)
                horizontalLineToRelative(96f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, 44f)
                close()
                moveTo(188f, 76f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 188f, 76f)
                close()
            }
        }.build()
        return _InstagramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _InstagramLogo: ImageVector? = null
