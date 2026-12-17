package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Counter24: ImageVector
    get() {
        if (_Counter24 != null) {
            return _Counter24!!
        }
        _Counter24 = ImageVector.Builder(
            name = "Counter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 8f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveTo(19f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, -2.85f, 3f)
                horizontalLineTo(4.85f)
                arcTo(3f, 3f, 0f, false, true, 2f, 17f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                close()
                moveTo(5f, 5.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6.25f)
                verticalLineToRelative(-13f)
                horizontalLineTo(5f)
                close()
                moveToRelative(7.75f, 13f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(-3.22f)
                curveToRelative(-0.17f, 0.08f, -0.36f, 0.15f, -0.57f, 0.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.36f, -1.46f)
                arcToRelative(1.96f, 1.96f, 0f, false, false, 1.05f, -0.68f)
                lineToRelative(0.01f, -0.02f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.35f, 0.44f)
                verticalLineToRelative(4.75f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1.25f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(2.75f, -11f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Counter24!!
    }

@Suppress("ObjectPropertyName")
private var _Counter24: ImageVector? = null
