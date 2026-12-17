package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Channel4: ImageVector
    get() {
        if (_Channel4 != null) {
            return _Channel4!!
        }
        _Channel4 = ImageVector.Builder(
            name = "Channel4",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.309f, 0f)
                lineToRelative(-0.33f, 0.412f)
                verticalLineToRelative(4.201f)
                lineToRelative(2.382f, -2.95f)
                close()
                moveToRelative(-1.155f, 1.201f)
                lineTo(10.707f, 4.22f)
                verticalLineToRelative(8.674f)
                horizontalLineToRelative(2.447f)
                close()
                moveToRelative(3.268f, 1.701f)
                lineToRelative(-2.443f, 3.02f)
                verticalLineToRelative(14.81f)
                horizontalLineToRelative(2.443f)
                close()
                moveTo(9.887f, 5.236f)
                lineToRelative(-6.201f, 7.657f)
                horizontalLineToRelative(3.142f)
                lineTo(9.887f, 9.12f)
                close()
                moveToRelative(-6.766f, 8.48f)
                verticalLineToRelative(2.444f)
                horizontalLineToRelative(10.033f)
                verticalLineToRelative(-2.443f)
                close()
                moveToRelative(14.125f, 0f)
                verticalLineToRelative(2.444f)
                horizontalLineToRelative(3.633f)
                verticalLineToRelative(-2.443f)
                close()
                moveToRelative(-6.539f, 3.268f)
                verticalLineTo(24f)
                horizontalLineToRelative(2.443f)
                verticalLineToRelative(-7.016f)
                close()
                moveToRelative(-3.271f, 4.573f)
                verticalLineTo(24f)
                horizontalLineToRelative(2.443f)
                verticalLineToRelative(-2.443f)
                close()
                moveToRelative(6.543f, 0f)
                verticalLineTo(24f)
                horizontalLineToRelative(5.189f)
                verticalLineToRelative(-2.443f)
                close()
            }
        }.build()
        return _Channel4!!
    }

@Suppress("ObjectPropertyName")
private var _Channel4: ImageVector? = null
