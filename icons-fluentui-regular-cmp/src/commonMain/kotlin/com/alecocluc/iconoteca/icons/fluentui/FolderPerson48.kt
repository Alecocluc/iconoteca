package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderPerson48: ImageVector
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
                moveTo(6.5f, 16f)
                verticalLineToRelative(-3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(6.46f)
                curveToRelative(0.34f, 0f, 0.65f, 0.13f, 0.89f, 0.37f)
                lineToRelative(3.38f, 3.38f)
                lineToRelative(-3.38f, 3.38f)
                curveToRelative(-0.24f, 0.24f, -0.55f, 0.37f, -0.89f, 0.37f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(3.75f, -10f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 12.25f)
                verticalLineToRelative(22.5f)
                curveTo(4f, 38.2f, 6.8f, 41f, 10.25f, 41f)
                horizontalLineToRelative(15.9f)
                curveToRelative(-0.1f, -0.49f, -0.15f, -0.99f, -0.15f, -1.5f)
                verticalLineTo(39f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, 0.02f, -0.5f)
                horizontalLineTo(10.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(10.21f)
                curveToRelative(1f, 0f, 1.95f, -0.4f, 2.66f, -1.1f)
                lineToRelative(3.9f, -3.9f)
                horizontalLineToRelative(14.48f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(6.39f)
                arcTo(6.98f, 6.98f, 0f, false, true, 44f, 29f)
                verticalLineTo(17.25f)
                curveTo(44f, 13.8f, 41.2f, 11f, 37.75f, 11f)
                horizontalLineTo(23.27f)
                lineToRelative(-3.9f, -3.9f)
                curveTo(18.67f, 6.4f, 17.7f, 6f, 16.7f, 6f)
                horizontalLineToRelative(-6.46f)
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
