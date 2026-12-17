package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleInclude28: ImageVector
    get() {
        if (_TableSimpleInclude28 != null) {
            return _TableSimpleInclude28!!
        }
        _TableSimpleInclude28 = ImageVector.Builder(
            name = "TableSimpleInclude28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(9.95f)
                lineToRelative(-0.3f, 0.3f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(22.25f, 12f)
                curveToRelative(1.09f, 0f, 2.07f, 0.46f, 2.75f, 1.2f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(9.13f)
                curveToRelative(0.32f, -0.08f, 0.65f, -0.13f, 1f, -0.13f)
                horizontalLineToRelative(6.5f)
                close()
                moveTo(12f, 15.75f)
                curveToRelative(0f, -0.35f, 0.05f, -0.68f, 0.13f, -1f)
                horizontalLineTo(3f)
                verticalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(6.45f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -1.2f, -2.75f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(1f, 0f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.75f, 13f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 15.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22.25f, 25f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 13f, 22.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _TableSimpleInclude28!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleInclude28: ImageVector? = null
