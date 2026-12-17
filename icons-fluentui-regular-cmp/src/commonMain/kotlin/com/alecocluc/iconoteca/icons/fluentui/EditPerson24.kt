package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditPerson24: ImageVector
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
                moveTo(20.95f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.06f, 0f)
                lineTo(3.94f, 15f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.07f)
                lineToRelative(5.25f, -5.25f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.2f, -1.92f)
                lineTo(7.95f, 19f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -0.77f, 0.43f)
                lineToRelative(-3.42f, 0.8f)
                lineToRelative(0.82f, -3.4f)
                curveToRelative(0.06f, -0.3f, 0.21f, -0.56f, 0.42f, -0.77f)
                lineToRelative(10f, -10f)
                lineTo(17.94f, 9f)
                lineToRelative(-1.05f, 1.05f)
                arcToRelative(3.52f, 3.52f, 0f, false, true, 1.92f, 0.2f)
                lineToRelative(2.14f, -2.14f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, 0f, -5.06f)
                close()
                moveToRelative(-4f, 1.06f)
                arcToRelative(2.08f, 2.08f, 0f, true, true, 2.94f, 2.94f)
                lineToRelative(-0.89f, 0.89f)
                lineTo(16.06f, 5f)
                lineToRelative(0.9f, -0.9f)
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
