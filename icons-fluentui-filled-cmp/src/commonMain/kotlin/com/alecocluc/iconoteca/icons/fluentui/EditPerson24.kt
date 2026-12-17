package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditPerson24: ImageVector
    get() {
        if (_EditPerson24 != null) {
            return _EditPerson24!!
        }
        _EditPerson24 = ImageVector.Builder(
            name = "EditPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.9f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, true, true, 5.05f, 5.06f)
                lineToRelative(-0.89f, 0.9f)
                lineTo(15f, 3.93f)
                lineToRelative(0.9f, -0.9f)
                close()
                moveTo(13.93f, 5f)
                lineToRelative(-10f, 10f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.07f)
                lineToRelative(5.25f, -5.25f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.56f, -4.56f)
                lineToRelative(0.19f, -0.19f)
                lineTo(13.94f, 5f)
                close()
                moveTo(20f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(13f, 20.44f, 13f, 18.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _EditPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _EditPerson24: ImageVector? = null
