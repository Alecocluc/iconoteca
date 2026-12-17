package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrawerArrowDownload24: ImageVector
    get() {
        if (_DrawerArrowDownload24 != null) {
            return _DrawerArrowDownload24!!
        }
        _DrawerArrowDownload24 = ImageVector.Builder(
            name = "DrawerArrowDownload24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 5f, -5.48f)
                verticalLineTo(6.8f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(17f, 6.79f)
                verticalLineTo(1.02f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -6f, 5.48f)
                close()
                moveToRelative(8.5f, 3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 19f, 9f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
                moveTo(6.25f, 4f)
                horizontalLineToRelative(4.25f)
                curveToRelative(-0.2f, 0.48f, -0.34f, 0.98f, -0.42f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(5.67f)
                curveToRelative(0.13f, 0.53f, 0.32f, 1.03f, 0.56f, 1.5f)
                horizontalLineTo(4.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(4.56f)
                curveToRelative(0.38f, 0f, 0.69f, 0.31f, 0.69f, 0.7f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                verticalLineToRelative(-0.06f)
                curveToRelative(0f, -0.38f, 0.31f, -0.69f, 0.7f, -0.69f)
                horizontalLineToRelative(4.55f)
                verticalLineToRelative(-1.73f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, 1.5f, -1.08f)
                verticalLineToRelative(7.56f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 18.75f)
                verticalLineTo(7.25f)
                curveTo(3f, 5.45f, 4.46f, 4f, 6.25f, 4f)
                close()
            }
        }.build()
        return _DrawerArrowDownload24!!
    }

@Suppress("ObjectPropertyName")
private var _DrawerArrowDownload24: ImageVector? = null
