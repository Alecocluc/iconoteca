package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderPerson24: ImageVector
    get() {
        if (_FolderPerson24 != null) {
            return _FolderPerson24!!
        }
        _FolderPerson24 = ImageVector.Builder(
            name = "FolderPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(6.13f)
                curveToRelative(0.2f, 0f, 0.39f, -0.08f, 0.53f, -0.22f)
                lineToRelative(2.59f, -2.6f)
                lineToRelative(-1.53f, -1.52f)
                curveToRelative(-0.42f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(5.26f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                close()
                moveToRelative(0f, 11.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(6.13f)
                curveToRelative(0.6f, 0f, 1.17f, -0.24f, 1.59f, -0.66f)
                lineToRelative(3.34f, -3.34f)
                horizontalLineToRelative(5.69f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(5.75f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -5.95f, 2.5f)
                horizontalLineToRelative(-0.28f)
                arcTo(2.77f, 2.77f, 0f, false, false, 13f, 19.77f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, 0.06f, 0.76f, 0.17f, 1.13f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                close()
                moveToRelative(19f, -3.25f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 21.44f, 14f, 19.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _FolderPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPerson24: ImageVector? = null
