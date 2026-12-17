package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderPeople20: ImageVector
    get() {
        if (_FolderPeople20 != null) {
            return _FolderPeople20!!
        }
        _FolderPeople20 = ImageVector.Builder(
            name = "FolderPeople20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(2.48f)
                curveToRelative(0.47f, 0f, 0.91f, 0.18f, 1.24f, 0.51f)
                lineTo(9.5f, 4.8f)
                lineTo(7.44f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(2f)
                verticalLineTo(5.5f)
                close()
                moveTo(2f, 8f)
                verticalLineToRelative(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(4.52f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 1.93f, -2.92f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 4.54f, -3f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, 2.51f, -0.35f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 5f)
                horizontalLineToRelative(-4.8f)
                lineTo(8.16f, 7.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.09f, 8f)
                horizontalLineTo(2f)
                close()
                moveToRelative(12.75f, 4.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveToRelative(3.5f, 0.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(16f, 16.6f)
                curveToRelative(0f, 1.18f, -0.8f, 2.4f, -3f, 2.4f)
                reflectiveCurveToRelative(-3f, -1.22f, -3f, -2.4f)
                curveToRelative(0f, -0.88f, 0.72f, -1.6f, 1.6f, -1.6f)
                horizontalLineToRelative(2.8f)
                curveToRelative(0.88f, 0f, 1.6f, 0.72f, 1.6f, 1.6f)
                close()
                moveToRelative(0.7f, 1.4f)
                horizontalLineToRelative(0.05f)
                curveToRelative(1.65f, 0f, 2.25f, -0.91f, 2.25f, -1.8f)
                curveToRelative(0f, -0.66f, -0.54f, -1.2f, -1.2f, -1.2f)
                horizontalLineToRelative(-1.35f)
                curveToRelative(0.34f, 0.44f, 0.55f, 1f, 0.55f, 1.6f)
                curveToRelative(0f, 0.46f, -0.09f, 0.95f, -0.3f, 1.4f)
                close()
            }
        }.build()
        return _FolderPeople20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPeople20: ImageVector? = null
