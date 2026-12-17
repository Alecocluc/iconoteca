package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonFeedback48: ImageVector
    get() {
        if (_PersonFeedback48 != null) {
            return _PersonFeedback48!!
        }
        _PersonFeedback48 = ImageVector.Builder(
            name = "PersonFeedback48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30.27f, 25f)
                curveToRelative(-0.24f, 0f, -0.49f, -0.04f, -0.73f, -0.12f)
                arcTo(2.21f, 2.21f, 0f, false, true, 28f, 22.75f)
                verticalLineToRelative(-2.81f)
                arcToRelative(4.76f, 4.76f, 0f, false, true, -4f, -4.69f)
                verticalLineToRelative(-6.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 28.75f, 4f)
                horizontalLineToRelative(11.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 45f, 8.75f)
                verticalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 40.25f, 20f)
                horizontalLineToRelative(-5.12f)
                lineToRelative(-3.08f, 4.1f)
                curveToRelative(-0.44f, 0.58f, -1.09f, 0.9f, -1.78f, 0.9f)
                close()
                moveTo(16f, 27.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveTo(3f, 34.79f)
                curveToRelative(0f, 0.09f, 0.15f, 9.21f, 13f, 9.21f)
                reflectiveCurveToRelative(13f, -9.12f, 13f, -9.21f)
                verticalLineToRelative(-1.04f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 30f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 33.75f)
                verticalLineToRelative(1.04f)
                close()
            }
        }.build()
        return _PersonFeedback48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback48: ImageVector? = null
