package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderOpenVertical24: ImageVector
    get() {
        if (_FolderOpenVertical24 != null) {
            return _FolderOpenVertical24!!
        }
        _FolderOpenVertical24 = ImageVector.Builder(
            name = "FolderOpenVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 5.25f)
                curveTo(21f, 3.45f, 19.55f, 2f, 17.75f, 2f)
                horizontalLineTo(8.84f)
                lineToRelative(3.54f, 2.04f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 2.12f, 3.69f)
                verticalLineTo(20f)
                horizontalLineToRelative(0.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-5.19f)
                lineToRelative(1.84f, -1.84f)
                curveToRelative(0.42f, -0.42f, 0.66f, -1f, 0.66f, -1.6f)
                verticalLineTo(5.26f)
                close()
                moveToRelative(-8f, 2.48f)
                verticalLineToRelative(13.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -3.37f, 1.95f)
                lineToRelative(-5.26f, -3.03f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 17.28f)
                verticalLineTo(4.26f)
                arcTo(2.25f, 2.25f, 0f, false, true, 6.37f, 2.3f)
                lineToRelative(5.26f, 3.03f)
                curveToRelative(0.85f, 0.5f, 1.37f, 1.4f, 1.37f, 2.39f)
                close()
            }
        }.build()
        return _FolderOpenVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenVertical24: ImageVector? = null
