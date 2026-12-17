package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelLeftContract24: ImageVector
    get() {
        if (_PanelLeftContract24 != null) {
            return _PanelLeftContract24!!
        }
        _PanelLeftContract24 = ImageVector.Builder(
            name = "PanelLeftContract24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.8f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.05f, -0.06f)
                lineToRelative(-2.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.12f)
                lineToRelative(2.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, -1.12f)
                lineToRelative(-1.05f, -0.94f)
                horizontalLineToRelative(3.55f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(13.7f)
                lineToRelative(1.05f, -0.94f)
                curveToRelative(0.31f, -0.28f, 0.33f, -0.75f, 0.06f, -1.06f)
                close()
                moveToRelative(-12.8f, 8f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 20f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 4f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(10.5f)
                close()
                moveToRelative(2.75f, 1.25f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.7f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(8f)
                verticalLineToRelative(13f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(4.75f, 0f)
                verticalLineToRelative(-13f)
                horizontalLineToRelative(9.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.7f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(9.5f)
                close()
            }
        }.build()
        return _PanelLeftContract24!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftContract24: ImageVector? = null
