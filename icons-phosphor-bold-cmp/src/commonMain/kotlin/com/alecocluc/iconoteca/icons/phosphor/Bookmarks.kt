package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bookmarks: ImageVector
    get() {
        if (_Bookmarks != null) {
            return _Bookmarks!!
        }
        _Bookmarks = ImageVector.Builder(
            name = "Bookmarks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 20f)
                horizontalLineTo(96f)
                arcTo(20f, 20f, 0f, false, false, 76f, 40f)
                verticalLineTo(60f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 80f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 19.32f, 9.51f)
                lineTo(108f, 199.14f)
                lineToRelative(44.69f, 34.37f)
                arcTo(12f, 12f, 0f, false, false, 172f, 224f)
                verticalLineTo(177.6f)
                lineToRelative(20.68f, 15.91f)
                arcTo(12f, 12f, 0f, false, false, 212f, 184f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 192f, 20f)
                close()
                moveTo(148f, 199.63f)
                lineToRelative(-32.69f, -25.14f)
                arcToRelative(12f, 12f, 0f, false, false, -14.63f, 0f)
                lineTo(68f, 199.63f)
                verticalLineTo(84f)
                horizontalLineToRelative(80f)
                close()
                moveToRelative(40f, -40f)
                lineToRelative(-16f, -12.3f)
                verticalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(100f)
                verticalLineTo(44f)
                horizontalLineToRelative(88f)
                close()
            }
        }.build()
        return _Bookmarks!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmarks: ImageVector? = null
