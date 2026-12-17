package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrawerArrowDownload24: ImageVector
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
                moveToRelative(1.5f, 1.7f)
                curveToRelative(-0.44f, 0.42f, -0.95f, 0.78f, -1.5f, 1.07f)
                verticalLineTo(14f)
                horizontalLineToRelative(-4.56f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.69f, 0.7f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                verticalLineToRelative(-0.06f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -0.7f, -0.69f)
                horizontalLineTo(4.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(6.23f)
                arcToRelative(6.46f, 6.46f, 0f, false, true, -0.56f, -1.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.83f)
                curveToRelative(0.08f, -0.52f, 0.22f, -1.02f, 0.42f, -1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 7.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 20.55f, 4.46f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineTo(11.2f)
                close()
                moveToRelative(-1.5f, 4.3f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(3.83f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 7.35f, 0f)
                horizontalLineToRelative(3.82f)
                close()
            }
        }.build()
        return _DrawerArrowDownload24!!
    }

@Suppress("ObjectPropertyName")
private var _DrawerArrowDownload24: ImageVector? = null
