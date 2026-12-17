package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelRightContract24: ImageVector
    get() {
        if (_PanelRightContract24 != null) {
            return _PanelRightContract24!!
        }
        _PanelRightContract24 = ImageVector.Builder(
            name = "PanelRightContract24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.2f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, -0.06f)
                lineToRelative(2.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.12f)
                lineToRelative(-2.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, -1.12f)
                lineToRelative(1.05f, -0.94f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(3.55f)
                lineToRelative(-1.05f, -0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.06f, -1.06f)
                close()
                moveToRelative(12.8f, 8f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 20f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 6.75f)
                verticalLineToRelative(10.5f)
                close()
                moveToRelative(-2.75f, 1.25f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.7f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(16f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(3.25f)
                close()
                moveToRelative(-4.75f, 0f)
                verticalLineToRelative(-13f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.7f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(9.75f)
                close()
            }
        }.build()
        return _PanelRightContract24!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightContract24: ImageVector? = null
