package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenPerson20: ImageVector
    get() {
        if (_ShareScreenPerson20 != null) {
            return _ShareScreenPerson20!!
        }
        _ShareScreenPerson20 = ImageVector.Builder(
            name = "ShareScreenPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(6.3f)
                curveToRelative(0.07f, -0.37f, 0.23f, -0.7f, 0.45f, -1f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 15f, 3f, 14.22f, 3f, 13.25f)
                verticalLineToRelative(-6.5f)
                curveTo(3f, 5.78f, 3.78f, 5f, 4.75f, 5f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(9.4f)
                curveToRelative(0.4f, 0.23f, 0.74f, 0.56f, 1f, 0.94f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(12.75f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 17.75f, 12f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _ShareScreenPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPerson20: ImageVector? = null
