package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableInsertColumn28: ImageVector
    get() {
        if (_TableInsertColumn28 != null) {
            return _TableInsertColumn28!!
        }
        _TableInsertColumn28 = ImageVector.Builder(
            name = "TableInsertColumn28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(20.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveTo(11.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9f, 5.75f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 11.75f, 25f)
                horizontalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19f, 22.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16.25f, 3f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(10.5f, 5.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(10f)
                horizontalLineToRelative(-7f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(0f, 5.75f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(0f, 6.5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _TableInsertColumn28!!
    }

@Suppress("ObjectPropertyName")
private var _TableInsertColumn28: ImageVector? = null
