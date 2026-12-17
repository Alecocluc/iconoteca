package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopArrowDownOff32: ImageVector
    get() {
        if (_DesktopArrowDownOff32 != null) {
            return _DesktopArrowDownOff32!!
        }
        _DesktopArrowDownOff32 = ImageVector.Builder(
            name = "DesktopArrowDownOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.59f, 25f)
                lineToRelative(4.7f, 4.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.4f)
                lineToRelative(0.46f, 0.47f)
                arcTo(3.24f, 3.24f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(15.5f)
                curveTo(2f, 23.55f, 3.46f, 25f, 5.25f, 25f)
                horizontalLineToRelative(6.76f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.58f)
                close()
                moveTo(30f, 21.75f)
                curveToRelative(0f, 1.27f, -0.73f, 2.38f, -1.8f, 2.91f)
                lineTo(20.54f, 17f)
                arcTo(8.99f, 8.99f, 0f, false, false, 30f, 14.72f)
                verticalLineToRelative(7.03f)
                close()
                moveTo(14.5f, 8.5f)
                curveToRelative(0f, 1.04f, 0.18f, 2.03f, 0.5f, 2.96f)
                lineTo(6.54f, 3f)
                horizontalLineToRelative(9.84f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, -1.88f, 5.5f)
                close()
                moveToRelative(9f, 7.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineToRelative(7.69f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineTo(23f, 11.44f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(14.01f, 25f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DesktopArrowDownOff32!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDownOff32: ImageVector? = null
