package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderPerson48: ImageVector
    get() {
        if (_FolderPerson48 != null) {
            return _FolderPerson48!!
        }
        _FolderPerson48 = ImageVector.Builder(
            name = "FolderPerson48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 12.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(12.71f)
                curveToRelative(0.34f, 0f, 0.65f, -0.13f, 0.89f, -0.37f)
                lineToRelative(5.15f, -5.15f)
                lineToRelative(-3.38f, -3.38f)
                curveTo(18.67f, 6.4f, 17.7f, 6f, 16.7f, 6f)
                horizontalLineToRelative(-6.46f)
                close()
                moveTo(4f, 34.75f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(12.71f)
                curveToRelative(1f, 0f, 1.95f, -0.4f, 2.66f, -1.1f)
                lineToRelative(6.4f, -6.4f)
                horizontalLineToRelative(11.98f)
                curveTo(41.2f, 11f, 44f, 13.8f, 44f, 17.25f)
                verticalLineTo(29f)
                arcToRelative(7f, 7f, 0f, true, false, -11.9f, 5f)
                horizontalLineTo(31f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.51f, 0.05f, 1.01f, 0.15f, 1.5f)
                horizontalLineToRelative(-15.9f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 34.75f)
                close()
                moveTo(42f, 29f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(4f, 10.5f)
                curveToRelative(0f, 3.5f, -3.15f, 6.5f, -9f, 6.5f)
                reflectiveCurveToRelative(-9f, -3f, -9f, -6.5f)
                verticalLineTo(39f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _FolderPerson48!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPerson48: ImageVector? = null
