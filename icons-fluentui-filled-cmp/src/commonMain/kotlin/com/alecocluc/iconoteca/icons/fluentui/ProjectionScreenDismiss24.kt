package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProjectionScreenDismiss24: ImageVector
    get() {
        if (_ProjectionScreenDismiss24 != null) {
            return _ProjectionScreenDismiss24!!
        }
        _ProjectionScreenDismiss24 = ImageVector.Builder(
            name = "ProjectionScreenDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(18.21f, 6.5f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(17.5f, 5.79f)
                lineToRelative(-1.65f, -1.64f)
                close()
                moveTo(17.5f, 13f)
                curveToRelative(1.29f, 0f, 2.49f, -0.38f, 3.5f, -1.02f)
                verticalLineToRelative(1.27f)
                arcTo(3.75f, 3.75f, 0f, false, true, 17.25f, 17f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-4.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 13.25f)
                verticalLineTo(5.91f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(8.52f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 5.48f, 10f)
                close()
            }
        }.build()
        return _ProjectionScreenDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectionScreenDismiss24: ImageVector? = null
