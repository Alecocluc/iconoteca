package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentMultipleProhibited24: ImageVector
    get() {
        if (_DocumentMultipleProhibited24 != null) {
            return _DocumentMultipleProhibited24!!
        }
        _DocumentMultipleProhibited24 = ImageVector.Builder(
            name = "DocumentMultipleProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6.75f)
                verticalLineTo(2f)
                horizontalLineTo(8.75f)
                curveTo(7.51f, 2f, 6.5f, 3f, 6.5f, 4.25f)
                verticalLineTo(11f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 6.19f, 8.5f)
                horizontalLineToRelative(5.06f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(9f)
                horizontalLineToRelative(-4.75f)
                curveTo(14.01f, 9f, 13f, 8f, 13f, 6.75f)
                close()
                moveTo(5.5f, 4.63f)
                verticalLineToRelative(6.45f)
                curveToRelative(-0.52f, 0.08f, -1.03f, 0.22f, -1.5f, 0.42f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.98f, 0.63f, -1.81f, 1.5f, -2.12f)
                close()
                moveTo(15.24f, 22f)
                horizontalLineTo(11.2f)
                curveToRelative(0.42f, -0.44f, 0.79f, -0.94f, 1.08f, -1.5f)
                horizontalLineToRelative(5.1f)
                curveToRelative(-0.31f, 0.88f, -1.15f, 1.5f, -2.13f, 1.5f)
                close()
                moveTo(14.5f, 6.75f)
                verticalLineTo(2.5f)
                lineToRelative(5f, 5f)
                horizontalLineToRelative(-4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(12f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-9.5f, 0f)
                curveToRelative(0f, 0.83f, 0.25f, 1.6f, 0.7f, 2.25f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(4f, 4f, 0f, false, false, -6.25f, 3.3f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, 3.3f, -6.25f)
                lineToRelative(-5.55f, 5.56f)
                curveToRelative(0.64f, 0.44f, 1.42f, 0.69f, 2.25f, 0.69f)
                close()
            }
        }.build()
        return _DocumentMultipleProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentMultipleProhibited24: ImageVector? = null
