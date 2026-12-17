package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderPeople24: ImageVector
    get() {
        if (_FolderPeople24 != null) {
            return _FolderPeople24!!
        }
        _FolderPeople24 = ImageVector.Builder(
            name = "FolderPeople24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(4.63f)
                curveToRelative(0.2f, 0f, 0.39f, -0.08f, 0.53f, -0.22f)
                lineToRelative(1.53f, -1.53f)
                lineToRelative(-1.53f, -1.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.53f, -0.22f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                close()
                moveToRelative(-1.5f, 0f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.59f, 0.66f)
                lineToRelative(1.84f, 1.84f)
                horizontalLineToRelative(7.19f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(4.75f)
                curveToRelative(-0.42f, -0.31f, -0.94f, -0.5f, -1.5f, -0.5f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7.19f)
                lineTo(9.72f, 8.84f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.66f, -1.6f, 0.66f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.8f)
                arcToRelative(4.31f, 4.31f, 0f, false, false, 0.07f, 1.5f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(15.5f, 17f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(2.57f, 0f, 3.5f, -1.52f, 3.5f, -3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.48f, 0.93f, 3f, 3.5f, 3f)
                close()
                moveToRelative(4f, -1.02f)
                lineToRelative(0.5f, 0.02f)
                curveToRelative(2.2f, 0f, 3f, -1.22f, 3f, -2.4f)
                curveToRelative(0f, -0.88f, -0.72f, -1.6f, -1.6f, -1.6f)
                horizontalLineToRelative(-2.16f)
                curveToRelative(0.47f, 0.53f, 0.76f, 1.23f, 0.76f, 2f)
                curveToRelative(0f, 0.66f, -0.14f, 1.35f, -0.5f, 1.98f)
                close()
                moveTo(22f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _FolderPeople24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPeople24: ImageVector? = null
